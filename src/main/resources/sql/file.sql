CREATE TABLE `file` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '文件id',
  `file_name` varchar(255) NOT NULL COMMENT '文件名',
  `file_path` varchar(255) NOT NULL COMMENT '文件路径',
  `file_size` bigint(20) NOT NULL COMMENT '文件大小',
  `file_type` varchar(255) NOT NULL COMMENT '文件类型',
  `file_suffix` varchar(255) NOT NULL COMMENT '文件后缀',
  `upload_user_id` bigint(20) NOT NULL COMMENT '上传人id',
  `upload_time` datetime NOT NULL COMMENT '上传时间',
  `status` tinyint(4) NOT NULL COMMENT '文件状态',
  `md5` varchar(255) NOT NULL COMMENT '文件md5值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='文件信息表';
