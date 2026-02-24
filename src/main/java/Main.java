public class Main {
    public static void main(String[] args) {
        DataRetriever dataRetriever = new DataRetriever();

        System.out.println(dataRetriever.findInvoiceTotals());
        System.out.println("***********************************");
        System.out.println(dataRetriever.findConfirmedAndPaidInvoiceTotals());
        System.out.println("***********************************");
        System.out.println(dataRetriever.computeStatusTotal());
        System.out.println("***********************************");
        System.out.println(dataRetriever.ComputeWeigtedTurnover());
        System.out.println("***********************************");
        System.out.println(dataRetriever.findInvoiceTaxSummaries());
        System.out.println("***********************************");
        System.out.println(dataRetriever.computeWeightedTurnoverTtc());
    }
}