CREATE TABLE students
(
    roll_number  VARCHAR(50) NOT NULL,
    name VARCHAR(50) NOT NULL,
    mobile_number NUMBER
);

INSERT INTO students(roll_number, name, mobile_number)
VALUES('7376211EI109', 'GOWTHAM SELVARAJ', 9345441411);
INSERT INTO students(roll_number, name, mobile_number)
VALUES('7376211EI124','MAHIMA PRANAVI', 9344677805);

INSERT ALL
    INTO students(roll_number, name, mobile_number) VALUES('7376211EI123', 'LORDSON DAVID', '8778604833')
    INTO students(roll_number, name, mobile_number) VALUES('7376211EI101' , 'AARTHI', '9876543210')
SELECT * FROM dual;

COMMIT;

SELECT * FROM students;

CREATE TABLE products(
    product_id NUMBER NOT NULL,
    name VARCHAR(50),
    product_cost NUMBER(5,2),
    product_retail NUMBER(5,2),
    product_type VARCHAR(10),
    store_id NUMBER NOT NULL,
    
    CONSTRAINT product_pk PRIMARY KEY (product_id)
)

INSERT ALL
    INTO products (product_id, name, product_cost, product_retail, product_type, store_id) VALUES (1001, 'Colgate Toothpaste', 2.45, 5.47, 'hygiene', 2)
    INTO products (product_id, name, product_cost, product_retail, product_type, store_id) VALUES (1002, 'Colgate Toothpaste', 2.25, 5.47, 'hygiene', 2)
    INTO products (product_id, name, product_cost, product_retail, product_type, store_id) VALUES (1003, 'Listerine Mouthwash', 1.75, 4.81, 'hygiene', 3)
SELECT * FROM dual;
    

SELECT * FROM products;


CREATE TABLE low_salary
(
    empno NUMBER,
    name VARCHAR2(50),
    salary NUMBER
)


INSERT ALL
WHEN sal > 3000 THEN
    INTO high_salary(empno, name, salary) values (empno, ename, sal)
WHEN sal BETWEEN 2000 AND 3000 THEN
    INTO average_salary(empno, name, salary) values (empno, ename, sal)
WHEN sal < 2000 THEN
    INTO low_salary(empno, name, salary) values (empno, ename, sal)
SELECT empno, ename, sal
FROM emp;

SELECT * from emp;

DESCRIBE low_salary;



 