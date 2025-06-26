-- auto-generated definition
create table team
(
    id          bigint auto_increment comment '主键'
        primary key,
    name        varchar(256)                       null comment '队伍名',
    description varchar(256)                       null comment '队伍描述',
    max_num     int      default 1                 not null comment '最大人数',
    expire_time datetime                           null comment '过期时间',
    user_id     bigint                             null comment '创建用户id',
    password    varchar(512)                       not null comment '队伍密码',
    status      int      default 0                 not null comment '队伍状态，0-公开；1-私有；2-加密',
    is_deleted  tinyint  default 0                 not null comment '逻辑删除，0-正常；1-删除',
    create_time datetime default CURRENT_TIMESTAMP null comment '创建时间',
    update_time datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间'
) comment '队伍表';