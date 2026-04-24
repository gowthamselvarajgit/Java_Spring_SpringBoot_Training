SET SERVEROUTPUT ON;
DECLARE 
    c_id customer.customer_id%type;
    c_fname customer.first_name%type;
    c_lname customer.last_name%type;
    c_mname customer.middle_name%type;
    c_add1 customer.address_line1%type;
    c_add2 customer.address_line2%type;
    c_city customer.city%type;
    c_country customer.country%type;
    c_date_added customer.date_added%type;
    c_region customer.region%type;
BEGIN

    c_id := &Customer_ID;
    c_fname := '&First_Name';
    c_lname := '&Last_Name';
    c_mname := '&Middle_Name';
    c_add1 := '&Address_Line_1';
    c_add2 := '&Address_Line_2';
    c_city := '&City';
    c_country := '&Country';
    c_date_added := TO_DATE('&Date_Added', 'YYYY-MM-DD');
    c_region := '&Region';
    
    INSERT INTO CUSTOMER(customer_id, first_name, last_name, middle_name, address_line1, address_line2, city, country, date_added, region)
    VALUES (c_id, c_fname, c_lname, c_mname, c_add1, c_add2, c_city, c_country, c_date_added, c_region);
    
    COMMIT;
    dbms_output.put_line('Data Successfully Added');

END;

select * from customer;