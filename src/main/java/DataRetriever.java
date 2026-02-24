import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    List<InvoiceTotal> findInvoiceTotals() {
        DbConnection dbConnection = new DbConnection();
        String query = "select i.id, i.customer_name, " +
                            "sum(" +
                            "   il.quantity*il.unit_price" +
                            ") as total " +
                            "from invoice i " +
                            "join invoice_line il on i.id = il.invoice_id " +
                            "group by i.id, i.customer_name;";
        try (Connection connection = dbConnection.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<InvoiceTotal> invoiceTotals = new ArrayList<>();
            while (resultSet.next()) {
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setTotal(resultSet.getDouble("total"));
                invoiceTotal.setCustomerName(resultSet.getString("customer_name"));
                invoiceTotal.setId(resultSet.getInt("id"));
                invoiceTotals.add(invoiceTotal);
            }
            return invoiceTotals;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
    List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals() {
        DbConnection dbConnection = new DbConnection();
        String query = """
                select i.id, i.customer_name, i.status,
                sum(
                    il.quantity*il.unit_price
                ) as total
                from invoice_line il
                join invoice i on i.id = il.invoice_id
                where i.status='CONFIRMED' or i.status='PAID'
                group by i.id, i.customer_name, i.status;
                """;
        try (Connection conn = dbConnection.getConnection()){
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<InvoiceTotal> invoiceTotals = new ArrayList<>();
            while (resultSet.next()) {
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setTotal(resultSet.getDouble("total"));
                invoiceTotal.setCustomerName(resultSet.getString("customer_name"));
                invoiceTotal.setId(resultSet.getInt("id"));
                invoiceTotal.setStatus(InvoiceStatus.valueOf(resultSet.getString("status")));
                invoiceTotals.add(invoiceTotal);
            }
            return invoiceTotals;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    InvoiceStatusTotal computeStatusTotal() {
        DbConnection dbConnection = new DbConnection();
        String query = """
            select
                sum(case when i.status = 'CONFIRMED'
                         then il.quantity * il.unit_price else 0 end) as confirmed_total,
                sum(case when i.status = 'PAID'
                         then il.quantity * il.unit_price else 0 end) as paid_total,
                sum(case when i.status = 'DRAFT'
                         then il.quantity * il.unit_price else 0 end) as draft_total
            from invoice_line il
            join invoice i on i.id = il.invoice_id;
            """;
        try (Connection conn = dbConnection.getConnection()){
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            InvoiceStatusTotal invoiceStatusTotal = new InvoiceStatusTotal();
            while (resultSet.next()) {
                invoiceStatusTotal.setTotalConfirmed(resultSet.getDouble("confirmed_total"));
                invoiceStatusTotal.setTotalDraft(resultSet.getDouble("draft_total"));
                invoiceStatusTotal.setTotalPaid(resultSet.getDouble("paid_total"));
            }
            return invoiceStatusTotal;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    Double ComputeWeigtedTurnover(){
        DbConnection dbConnection = new DbConnection();
        String query = """
            select sum(
                case
                    when i.status = 'CONFIRMED'
                       then il.quantity * il.unit_price * 0.5
                    when i.status = 'PAID'
                        then il.quantity * il.unit_price * 1
                    else 0
                end) as total
                from invoice_line il
                join invoice i on i.id = il.invoice_id;
        """;
        try (Connection conn = dbConnection.getConnection()){
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            double total = 0.0;
            if (resultSet.next()) {
                total = resultSet.getDouble("total");
            }
            return total;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
    List<InvoiceTaxSummary> findInvoiceTaxSummaries(){
        DbConnection dbConnection = new DbConnection();
        String query = """
                select i.id,
                    sum(
                        il.quantity * il.unit_price
                    ) as ht,
                    round(sum(
                        il.quantity * il.unit_price
                    )*(t.rate/100),2) as tax,
                    round(sum(
                        il.quantity * il.unit_price
                    )*(1+(t.rate/100)),2) as ttc
                    from invoice i
                    inner join invoice_line il on i.id = il.invoice_id
                    cross join tax_config t
                    group by i.id, t.rate;
                """;
        /*String query = """
                with taxes as (
                    select i.id, t.label,
                        round(sum(
                            il.quantity*il.unit_price
                        )*(t.rate/100),2) as tax_total
                    from invoice i
                    inner join invoice_line il
                    on i.id = il.invoice_id
                    cross join tax_config t
                    group by i.id, t.label, t.rate
                )
                select t.id,
                    sum(
                        il.quantity*il.unit_price
                    ) as ht,
                    t.label, t.tax_total,
                    sum(
                        il.quantity*il.unit_price
                    )+t.tax_total as ttc
                    from taxes t
                    inner join invoice_line il
                    on il.invoice_id = t.id
                    group by t.id, t.label, t.tax_total;
                """*/
        try(Connection conn = dbConnection.getConnection()){
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<InvoiceTaxSummary> invoiceTaxSummaries = new ArrayList<>();
            while (resultSet.next()) {
                InvoiceTaxSummary invoiceTaxSummary = new InvoiceTaxSummary();
                invoiceTaxSummary.setId(resultSet.getInt("id"));
                invoiceTaxSummary.setHt(resultSet.getDouble("ht"));
                invoiceTaxSummary.setTtc(resultSet.getDouble("ttc"));
                invoiceTaxSummary.setTaxes(resultSet.getDouble("tax"));
                invoiceTaxSummaries.add(invoiceTaxSummary);
            }
            return invoiceTaxSummaries;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    BigDecimal computeWeightedTurnoverTtc(){
        DbConnection dbConnection = new DbConnection();
        String query = """
                select
                    round(sum(
                        case
                        when i.status = 'PAID' then il.quantity * il.unit_price*(1+(t.rate/100))
                        when i.status = 'CONFIRMED' then (il.quantity * il.unit_price)*0.5*(1+(t.rate/100))
                        else 0
                        end
                    ),2) as ttc
                    from invoice i
                    inner join invoice_line il on i.id = il.invoice_id
                    cross join tax_config t
                    group by t.rate;
                """;
        try (Connection conn = dbConnection.getConnection()){
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            BigDecimal total = new BigDecimal(0);
            if (resultSet.next()) {
                total = resultSet.getBigDecimal("ttc");
            }
            return total;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
