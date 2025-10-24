insert into Item(id,name,price) values(1,'Pen',5);
insert into Item(id,name,price) values(2,'Book',10);
insert into Item(id,name,price) values(3,'Bag',30);
insert into Item(id,name,price) values(4,'Pencil',3);
insert into Item(id,name,price) values(5,'Shoe',45);
insert into Item(id,name,price) values(6,'Box',5);
insert into Item(id,name,price) values(7,'Cap',25);

insert into Inventory(item_id,qty,type) values(1,5,'T');
insert into Inventory(item_id,qty,type) values(2,10,'T');
insert into Inventory(item_id,qty,type) values(3,30,'T');
insert into Inventory(item_id,qty,type) values(4,3,'T');
insert into Inventory(item_id,qty,type) values(5,45,'T');
insert into Inventory(item_id,qty,type) values(7,25,'T');
insert into Inventory(item_id,qty,type) values(5,10,'W');

insert into Orders(order_no,item_id,qty) values('O1',1,2);
insert into Orders(order_no,item_id,qty) values('O2',2,3);
insert into Orders(order_no,item_id,qty) values('O3',5,4);
insert into Orders(order_no,item_id,qty) values('O4',4,1);
insert into Orders(order_no,item_id,qty) values('O5',5,2);
insert into Orders(order_no,item_id,qty) values('O6',6,3);
insert into Orders(order_no,item_id,qty) values('O7',1,5);
insert into Orders(order_no,item_id,qty) values('O8',2,4);
insert into Orders(order_no,item_id,qty) values('O9',3,2);
insert into Orders(order_no,item_id,qty) values('O10',4,3);
