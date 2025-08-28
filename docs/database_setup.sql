-- 汽车货品商城数据库设置脚本
-- 请在Navicat中执行此脚本

-- 1. 确保数据库存在
CREATE DATABASE IF NOT EXISTS admin_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE admin_system;

-- 2. 创建用户表（如果不存在）
CREATE TABLE IF NOT EXISTS `user` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    status VARCHAR(20) DEFAULT 'ENABLED',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 3. 创建汽车表（如果不存在）
CREATE TABLE IF NOT EXISTS `car` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    year INT NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    status VARCHAR(20) DEFAULT '在售',
    stock INT DEFAULT 0,
    description TEXT,
    image_url VARCHAR(500),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 4. 创建货品表（如果不存在）
CREATE TABLE IF NOT EXISTS `goods` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT DEFAULT 0,
    supplier VARCHAR(200),
    description TEXT,
    image_url VARCHAR(500),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 5. 创建订单表（如果不存在）
CREATE TABLE IF NOT EXISTS `order` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    customer_name VARCHAR(100) NOT NULL,
    customer_phone VARCHAR(20),
    order_type VARCHAR(50) NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,
    status VARCHAR(20) DEFAULT '处理中',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 6. 创建订单详情表（如果不存在）
CREATE TABLE IF NOT EXISTS `order_detail` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_type ENUM('CAR','GOODS') NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (order_id) REFERENCES `order`(id) ON DELETE CASCADE
);

-- 7. 插入默认管理员用户（密码：123456）
INSERT INTO `user` (username, password, role, status) VALUES 
('admin', '$2a$10$gP4MHcTIwFMncTIwFMncTIwFMncTIwFMncTIwFMncTIwFMncTIwFMnc', 'SUPER_ADMIN', 'ENABLED'),
('manager', '$2a$10$gP4MHcTIwFMncTIwFMncTIwFMncTIwFMncTIwFMncTIwFMncTIwFMnc', 'ADMIN', 'ENABLED')
ON DUPLICATE KEY UPDATE password = VALUES(password);

-- 8. 插入示例汽车数据
INSERT INTO `car` (brand, model, year, price, status, stock, description, image_url) VALUES 
('Tesla', 'Model 3', 2024, 299900.00, '在售', 10, '特斯拉Model 3纯电动轿车', 'https://source.unsplash.com/400x300/?tesla+car'),
('BMW', 'X5', 2024, 899900.00, '在售', 8, '宝马X5豪华SUV', 'https://source.unsplash.com/400x300/?bmw+car'),
('Audi', 'A6L', 2024, 459800.00, '在售', 12, '奥迪A6L豪华轿车', 'https://source.unsplash.com/400x300/?audi+car'),
('Mercedes', 'C-Class', 2024, 389800.00, '在售', 15, '奔驰C级轿车', 'https://source.unsplash.com/400x300/?mercedes+car'),
('Toyota', 'Camry', 2024, 259800.00, '在售', 20, '丰田凯美瑞轿车', 'https://source.unsplash.com/400x300/?toyota+car')
ON DUPLICATE KEY UPDATE stock = VALUES(stock);

-- 9. 插入示例货品数据
INSERT INTO `goods` (name, category, price, stock, supplier, description, image_url) VALUES 
('高性能机油', '发动机系统', 299.00, 100, '壳牌石油', '全合成机油，适用于高性能发动机', 'https://source.unsplash.com/400x300/?engine+oil'),
('刹车片', '制动系统', 199.00, 80, '博世', '高性能刹车片，制动效果优异', 'https://source.unsplash.com/400x300/?brake+pads'),
('前保险杠', '车身配件', 899.00, 25, '原厂配件', '原厂前保险杠，完美匹配', 'https://source.unsplash.com/400x300/?car+bumper'),
('减震器', '行走系统', 599.00, 60, 'KYB', '高性能减震器，提升驾驶舒适性', 'https://source.unsplash.com/400x300/?shock+absorber'),
('LED大灯', '电气系统', 1299.00, 40, '飞利浦', '高亮度LED大灯，夜间行车更安全', 'https://source.unsplash.com/400x300/?led+headlight')
ON DUPLICATE KEY UPDATE stock = VALUES(stock);

-- 10. 查看数据
SELECT '用户表' as table_name, COUNT(*) as count FROM `user`
UNION ALL
SELECT '汽车表', COUNT(*) FROM `car`
UNION ALL
SELECT '货品表', COUNT(*) FROM `goods`
UNION ALL
SELECT '订单表', COUNT(*) FROM `order`;



