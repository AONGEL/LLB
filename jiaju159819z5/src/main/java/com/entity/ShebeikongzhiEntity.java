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
 * 设备控制
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@TableName("shebeikongzhi")
@Data
public class ShebeikongzhiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShebeikongzhiEntity() {
		
	}
	
	public ShebeikongzhiEntity(T t) {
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
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 设备名称
	 */
							private String shebeimingcheng;
	
	/**
	 * 设备类型
	 */
							private String shebeileixing;
	
	/**
	 * 型号
	 */
							private String xinghao;
	
	/**
	 * 灯光开关
	 */
							private String dengguangkaiguan;
	
	/**
	 * 温度调节
	 */
							private String wendudiaojie;
	
	/**
	 * 运行时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date yunxingshijian;
	
	/**
	 * 停止时间
	 */
				@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
					private Date tingzhishijian;
	
	/**
	 * 设备图片
	 */
							private String shebeitupian;
	
	/**
	 * 成员账号
	 */
							private String chengyuanzhanghao;
	
	/**
	 * 成员姓名
	 */
							private String chengyuanxingming;
	
	/**
	 * 访客账号
	 */
							private String fangkezhanghao;
	
	/**
	 * 访客姓名
	 */
							private String fangkexingming;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
