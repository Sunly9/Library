package com.library.entity;

import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

/**
 * 读者实体类（对应数据库reader表）
 */
@Data
@Entity
@Table(name = "reader")
@DynamicInsert
@DynamicUpdate
public class Reader {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 读者编号（唯一）
    @Column(name = "reader_no", unique = true, nullable = false, length = 50)
    private String readerNo;

    // 读者姓名（中文）
    @Column(name = "reader_name", nullable = false, length = 50)
    private String readerName;

    // 性别：0-男 1-女
    @Column(name = "gender")
    private Integer gender;

    // 联系电话
    @Column(name = "phone", length = 20)
    private String phone;

    // 身份证号
    @Column(name = "id_card", length = 20)
    private String idCard;

    // 读者类型：0-学生 1-教师 2-社会人员
    @Column(name = "reader_type")
    private Integer readerType;

    // 注册时间
    @Column(name = "register_time")
    private Date registerTime = new Date();

    // 状态：0-正常 1-禁用
    @Column(name = "status")
    private Integer status = 0;
}