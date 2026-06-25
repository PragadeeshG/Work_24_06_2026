create table if not exists custom_compliance_attributes(
attribute_id bigint not null,
attribute_code varchar(255) null,
attribute_name varchar(255) null,
attribute_description varchar(255) null,
attribute_category varchar(255) null,
attribute_data_type varchar(255) null,
attribute_length bigint null,
default_value varchar(255) null,
validation_pattern varchar(255) null,
compliance_framework varchar(255) null,
created_by varchar(255) null,
created_date varchar(255) null,
constraint custom_compliance_attributes_pk primary key(attribute_id));