
    set client_min_messages = WARNING;

    alter table if exists addresses 
       drop constraint if exists FK1fa36y2oqhao3wgg2rw1pi459;

    alter table if exists botanicals 
       drop constraint if exists FKphbx5nq93dl9gepts2bl8knot;

    alter table if exists cart_items 
       drop constraint if exists FKpcttvuq4mxppo8sxggjtn5i2c;

    alter table if exists cart_items 
       drop constraint if exists FK7kwb44ek0r3msqapkgodivv7m;

    alter table if exists cart_items 
       drop constraint if exists FK1re40cjegsfvw58xrkdp6bac6;

    alter table if exists carts 
       drop constraint if exists FKb5o626f86h46m4s7ms6ginnop;

    alter table if exists custom_gin_botanicals 
       drop constraint if exists FKeydkvawr3xt7aefnxjw1m9xkl;

    alter table if exists custom_gin_botanicals 
       drop constraint if exists FK7987mbrd8ol6g3mtdbbgpyc9o;

    alter table if exists custom_gins 
       drop constraint if exists FKfyrg6rfpujltccuarqe6wk3ij;

    alter table if exists order_item_botanicals 
       drop constraint if exists FKd025npa7kt3bdkjkmry11g766;

    alter table if exists order_item_botanicals 
       drop constraint if exists FK3xxk2me36l4gpr3f9iiysyvmt;

    alter table if exists order_items 
       drop constraint if exists FK6yc1nai7kq73vffvwr0y166hh;

    alter table if exists order_items 
       drop constraint if exists FKbioxgbv59vetrxe0ejfubep1w;

    alter table if exists order_items 
       drop constraint if exists FKocimc7dtr037rh4ls4l95nlfi;

    alter table if exists orders 
       drop constraint if exists FKmk6q95x8ffidq82wlqjaq7sqc;

    alter table if exists orders 
       drop constraint if exists FK32ql8ubntj5uh44ph9659tiih;

    alter table if exists payments 
       drop constraint if exists FK81gagumt0r8y3rmudcgpbk42l;

    alter table if exists product_botanicals 
       drop constraint if exists FK3pjpb65f1tk1cnvn1ix3g1u2j;

    alter table if exists product_botanicals 
       drop constraint if exists FK6qjela1770qkabwt1ewxifpnv;

    drop table if exists addresses cascade;

    drop table if exists botanicals cascade;

    drop table if exists cart_items cascade;

    drop table if exists carts cascade;

    drop table if exists categories cascade;

    drop table if exists custom_gin_botanicals cascade;

    drop table if exists custom_gins cascade;

    drop table if exists home cascade;

    drop table if exists order_item_botanicals cascade;

    drop table if exists order_items cascade;

    drop table if exists orders cascade;

    drop table if exists payments cascade;

    drop table if exists product_botanicals cascade;

    drop table if exists products cascade;

    drop table if exists users cascade;
