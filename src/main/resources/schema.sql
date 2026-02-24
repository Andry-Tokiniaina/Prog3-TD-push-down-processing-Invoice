CREATE TYPE invoice_status AS ENUM ('DRAFT', 'CONFIRMED', 'PAID');

CREATE TABLE invoice (
    id serial primary key,
    customer_name varchar not null,
    status invoice_status
);

CREATE TABLE invoice_line(
    id serial primary key,
    invoice_id int not null references invoice(id),
    label varchar not null ,
    quantity int not null,
    unit_price numeric(10,2) not null
);

CREATE TABLE tax_config (
  id serial primary key,
  label varchar not null,
  rate numeric(5,2) not null
);