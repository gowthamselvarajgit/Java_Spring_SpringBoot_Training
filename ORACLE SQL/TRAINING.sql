CREATE TABLE students_data(
    roll_number VARCHAR(50) NOT NULL,
    name VARCHAR(50) NOT NULL,
    date_of_birth DATE,
    mobile_number NUMBER,
    
    CONSTRAINT roll_number_pk PRIMARY KEY (roll_number)
)

CREATE TABLE course_data(
    course_id NUMBER NOT NULL,
    roll_number VARCHAR(50) NOT NULL,
    course_name VARCHAR(50),
    
    CONSTRAINT course_id_pk PRIMARY KEY (course_id)
)

ALTER TABLE course_data
    ADD CONSTRAINT fk_course_roll
    FOREIGN KEY (roll_number)
    REFERENCES students_data(roll_number);


INSERT ALL
    INTO students_data VALUES ('7376211EI109', 'GOWTHAM SELVARAJ', TO_DATE('2004-02-19','YYYY-MM-DD'), '9345441411')
    INTO students_data VALUES ('7376211EI124', 'MAHIMA PRANAVI',   TO_DATE('2004-05-26','YYYY-MM-DD'), '9344677805')
    INTO students_data VALUES ('7376211EI123', 'LORDSON DAVID',    TO_DATE('2004-06-13','YYYY-MM-DD'), '8667304833')
SELECT * FROM DUAL;

INSERT ALL
    INTO course_data VALUES ('101', '7376211EI109', 'Java Standard')
    INTO course_data VALUES ('102', '7376211EI124', 'Java Backend')
    INTO course_data VALUES ('103', '7376211EI123', 'Support')
SELECT * FROM DUAL;

SELECT * FROM students_data;
SELECT * FROM course_data;

COMMIT;