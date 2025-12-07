-- =============================================
-- 图书馆管理系统完整SQL脚本（全中文适配）
-- 适用：MySQL 5.7+/8.0+，字符集UTF8MB4（兼容所有中文+emoji）
-- =============================================

-- 1. 创建数据库（若不存在），指定中文编码
DROP DATABASE IF EXISTS library_db;
CREATE DATABASE IF NOT EXISTS library_db
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_general_ci;

-- 2. 使用该数据库
USE library_db;

-- 3. 创建图书表（book）
DROP TABLE IF EXISTS book;
CREATE TABLE book (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '图书ID（主键）',
    book_no VARCHAR(50) NOT NULL COMMENT '图书编号（唯一）',
    book_name VARCHAR(200) NOT NULL COMMENT '图书名称（中文）',
    author VARCHAR(100) NOT NULL COMMENT '作者（中文）',
    publisher VARCHAR(100) NOT NULL COMMENT '出版社（中文）',
    publish_date DATE NULL COMMENT '出版日期',
    category VARCHAR(50) NULL COMMENT '图书分类（中文：小说/科技/历史等）',
    stock INT NOT NULL DEFAULT 0 COMMENT '库存数量',
    borrow_count INT NULL DEFAULT 0 COMMENT '借阅次数',
    status INT NULL DEFAULT 0 COMMENT '状态：0-可借阅 1-已下架 2-维修中',
    create_time DATETIME NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_book_no (book_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书信息表';

-- 4. 创建读者表（reader）
DROP TABLE IF EXISTS reader;
CREATE TABLE reader (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '读者ID（主键）',
    reader_no VARCHAR(50) NOT NULL COMMENT '读者编号（唯一）',
    reader_name VARCHAR(50) NOT NULL COMMENT '读者姓名（中文）',
    gender INT NULL COMMENT '性别：0-男 1-女',
    phone VARCHAR(20) NULL COMMENT '联系电话',
    id_card VARCHAR(20) NULL COMMENT '身份证号',
    reader_type INT NULL COMMENT '读者类型：0-学生 1-教师 2-社会人员',
    register_time DATETIME NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    status INT NULL DEFAULT 0 COMMENT '状态：0-正常 1-禁用',
    PRIMARY KEY (id),
    UNIQUE KEY uk_reader_no (reader_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='读者信息表';

-- 5. 创建借阅记录表（borrow_record）
DROP TABLE IF EXISTS borrow_record;
CREATE TABLE borrow_record (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '记录ID（主键）',
    book_id BIGINT NOT NULL COMMENT '图书ID（关联book表）',
    reader_id BIGINT NOT NULL COMMENT '读者ID（关联reader表）',
    borrow_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '借阅日期',
    return_date DATETIME NOT NULL COMMENT '应还日期',
    actual_return_date DATETIME NULL COMMENT '实际归还日期',
    status INT NULL DEFAULT 0 COMMENT '状态：0-未归还 1-已归还 2-逾期',
    operator VARCHAR(50) NULL COMMENT '操作员（中文）',
    PRIMARY KEY (id),
    KEY idx_book_id (book_id),
    KEY idx_reader_id (reader_id),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅记录表';

-- 6. 插入中文测试数据 - 图书表
INSERT INTO book (book_no, book_name, author, publisher, publish_date, category, stock, borrow_count, status) VALUES
('BK001', '三体（全三册）', '刘慈欣', '重庆出版社', '2008-01-01', '科幻小说', 10, 25, 0),
('BK002', '红楼梦（典藏版）', '曹雪芹', '人民文学出版社', '1996-07-01', '古典文学', 8, 42, 0),
('BK003', 'Java编程思想（第4版）', 'Bruce Eckel（布鲁斯·埃克尔）', '机械工业出版社', '2007-06-01', '计算机/编程', 5, 18, 0),
('BK004', '百年孤独', '加西亚·马尔克斯', '南海出版公司', '2011-06-01', '外国文学', 6, 30, 0),
('BK005', '中国通史（全彩版）', '吕思勉', '中华书局', '2019-01-01', '历史/中国史', 4, 12, 0),
('BK006', '算法导论（第3版）', 'Thomas H. Cormen', '机械工业出版社', '2013-01-01', '计算机/算法', 3, 9, 0),
('BK007', '平凡的世界（全三册）', '路遥', '北京十月文艺出版社', '2017-08-01', '当代文学', 7, 35, 0),
('BK008', '本草纲目（校注本）', '李时珍', '人民卫生出版社', '2011-05-01', '医学/古籍', 2, 5, 1); -- 已下架

-- 7. 插入中文测试数据 - 读者表
INSERT INTO reader (reader_no, reader_name, gender, phone, id_card, reader_type, status) VALUES
('RD001', '张三', 0, '13800138000', '110101199001011234', 0, 0), -- 学生/男
('RD002', '李四', 1, '13900139000', '110101198505056789', 1, 0), -- 教师/女
('RD003', '王五', 0, '13700137000', '110101197808089876', 2, 0), -- 社会人员/男
('RD004', '赵六', 1, '13600136000', '110101199512124321', 0, 0), -- 学生/女
('RD005', '钱七', 0, '13500135000', '110101198203037654', 2, 1); -- 社会人员/男（禁用）

-- 8. 插入中文测试数据 - 借阅记录表
INSERT INTO borrow_record (book_id, reader_id, borrow_date, return_date, actual_return_date, status, operator) VALUES
-- 未归还记录
(1, 1, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NULL, 0, '管理员-张小明'),
(2, 2, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NULL, 0, '管理员-李小红'),
(7, 3, NOW(), DATE_ADD(NOW(), INTERVAL 30 DAY), NULL, 0, '管理员-王小花'),
-- 已归还记录
(3, 3, DATE_SUB(NOW(), INTERVAL 40 DAY), DATE_SUB(NOW(), INTERVAL 10 DAY), NOW(), 1, '管理员-张小明'),
(4, 1, DATE_SUB(NOW(), INTERVAL 60 DAY), DATE_SUB(NOW(), INTERVAL 30 DAY), DATE_SUB(NOW(), INTERVAL 25 DAY), 1, '管理员-李小红'),
-- 逾期记录
(5, 2, DATE_SUB(NOW(), INTERVAL 45 DAY), DATE_SUB(NOW(), INTERVAL 15 DAY), NULL, 2, '管理员-王小花');

-- 9. 查看数据（验证）
SELECT '图书表数据' AS '验证项';
SELECT id, book_no, book_name, author, stock, status FROM book LIMIT 5;

SELECT '读者表数据' AS '验证项';
SELECT id, reader_no, reader_name, gender, reader_type, status FROM reader LIMIT 5;

SELECT '借阅记录表数据' AS '验证项';
SELECT id, book_id, reader_id, borrow_date, return_date, status, operator FROM borrow_record LIMIT 5;

-- 执行完成提示
SELECT 'library.sql 执行成功！数据库初始化完成' AS '执行结果';