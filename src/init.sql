drop table camera;
drop table inventory;
drop table inventory_type;
drop table log;
drop table storage;
drop table contact;
drop table employee;
drop table material;
drop table position;

drop sequence camera_seq;
drop sequence contact_seq;
drop sequence employee_seq;
drop sequence inventory_seq;
drop sequence inventory_type_seq;
drop sequence log_seq;
drop sequence material_seq;
drop sequence position_seq;
drop sequence storage_seq;

create sequence position_seq start with 1 increment by 1 nocycle nocache;
create sequence material_seq start with 1 increment by 1 nocycle nocache;
create sequence inventory_type_seq start with 1 increment by 1 nocycle nocache;
create sequence employee_seq start with 1 increment by 1 nocycle nocache;
create sequence storage_seq start with 1 increment by 1 nocycle nocache;
create sequence inventory_seq start with 1 increment by 1 nocycle nocache;
create sequence contact_seq start with 1 increment by 1 nocycle nocache;
create sequence log_seq start with 1 increment by 1 nocycle nocache;
create sequence camera_seq start with 1 increment by 1 nocycle nocache;

create table position (
	seq number primary key,
	position_name varchar2(30) unique,
	role varchar2(100) default 'inventory'
);

create table material (
	seq number primary key,
	material_name varchar2(30) unique
);

create table inventory_type (
	seq number primary key,
	inventory_type_name varchar2(30) unique
);

create table employee (
	seq number primary key,
	id varchar2(20) unique,
	password varchar2(20),
	name varchar2(20) not null,
	position_seq number not null,
	foreign key (position_seq) references position(seq)
);

create table storage (
	seq number primary key,
	current_amount number(18,7) default 0 not null 	check (current_amount >= 0 and current_amount <= 10000000000),
	min_amount number(18,7) default 0 not null 	check (min_amount >= 0 and min_amount <= 10000000000),
	max_amount number(18,7) default 0 not null	check (max_amount >= 0 and max_amount <= 10000000000),
	material_seq number unique,
	foreign key (material_seq) references material(seq) on delete cascade
);

create table contact (
	seq number primary key,
	company_name varchar2(30) not null,
	phone_num varchar2(20),
	address varchar2(50),
	employee_seq number not null,
	foreign key (employee_seq) references employee(seq)
);

create table inventory (
	seq number primary key,
	inventory_date date default sysdate,
	inventory_type_seq number not null,
	inventory_amount number(20) not null,
	storage_seq number not null,
	contact_seq number not null,
	writer_id varchar2(20) not null,
	foreign key (inventory_type_seq) references inventory_type(seq),
	foreign key (storage_seq) references storage(seq) on delete cascade,
	foreign key (contact_seq) references contact(seq)
);

create table log (
	seq number primary key,
	log_content varchar2(50) not null,
	user_seq number not null,
	user_id varchar2(20) not null,
	log_date date not null
);

create table camera (
	seq number primary key,
	url varchar2(50) not null,
	port varchar(10) not null,
	usage varchar2(30)
);

insert into material values (material_seq.nextval, 'tabular aluminum');
insert into inventory_type values (inventory_type_seq.nextval, 'carry_in');
insert into inventory_type values (inventory_type_seq.nextval, 'carry_out');
insert into position values (position_seq.nextval, 'super-admin', 'employee,position,contact,inventory,inventorytype,material,storage');
insert into position values (position_seq.nextval, 'high-admin', 'employee,position,contact,inventory,material,storage');
insert into position values (position_seq.nextval, 'mid-admin', 'contact,inventory');
insert into position values (position_seq.nextval, 'staff', 'inventory'); 
insert into employee values (employee_seq.nextval, 'super_admin', 'qwe123@@', 'kim', 1);
insert into employee values (employee_seq.nextval, 'high_admin', 'qwe123@@', 'park', 2);
insert into employee values (employee_seq.nextval, 'mid_admin', 'qwe123@@', 'choi', 3);
insert into employee values (employee_seq.nextval, 'staff', 'qwe123@@', 'roh', 4);
insert into storage values (storage_seq.nextval, 0, 0, 10000, 1);
insert into contact values (contact_seq.nextval, 'hanhwa', '010-2233-3344', '광주광역시 북구 우산동 12-1', 3);
insert into camera values (camera_seq.nextval, 'https://localhost', '8080', 'unload_zone');

commit;