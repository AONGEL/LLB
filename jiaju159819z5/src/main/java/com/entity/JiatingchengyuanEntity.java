package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import cn.hutool.core.annotation.Alias;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 家庭成员
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-19 15:57:36
 */
@TableName("jiatingchengyuan")
@Data
public class JiatingchengyuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiatingchengyuanEntity() {
		
	}
	
	public JiatingchengyuanEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId
	private Long id;
	/**
	 * 成员账号
	 */
							private String chengyuanzhanghao;
	
	/**
	 * 密码
	 */
							private String mima;
	
	/**
	 * 成员姓名
	 */
							private String chengyuanxingming;
	
	/**
	 * 性别
	 */
							private String xingbie;
	
	/**
	 * 手机号
	 */
							private String shoujihao;
	
	/**
	 * 头像
	 */
							private String touxiang;
	
	/**
	 * 状态
	 */
							private Integer status;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
