package com.entity.model;

import com.entity.ChangjingguanliEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场景管理
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public class ChangjingguanliModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 触发条件
	 */
	
	private String chufatiaojian;
		
	/**
	 * 联动动作
	 */
	
	private String liandongdongzuo;
		
	/**
	 * 联动指令
	 */
	
	private String liandongzhiling;
				
	
	/**
	 * 设置：触发条件
	 */
	 
	public void setChufatiaojian(String chufatiaojian) {
		this.chufatiaojian = chufatiaojian;
	}
	
	/**
	 * 获取：触发条件
	 */
	public String getChufatiaojian() {
		return chufatiaojian;
	}
				
	
	/**
	 * 设置：联动动作
	 */
	 
	public void setLiandongdongzuo(String liandongdongzuo) {
		this.liandongdongzuo = liandongdongzuo;
	}
	
	/**
	 * 获取：联动动作
	 */
	public String getLiandongdongzuo() {
		return liandongdongzuo;
	}
				
	
	/**
	 * 设置：联动指令
	 */
	 
	public void setLiandongzhiling(String liandongzhiling) {
		this.liandongzhiling = liandongzhiling;
	}
	
	/**
	 * 获取：联动指令
	 */
	public String getLiandongzhiling() {
		return liandongzhiling;
	}
			
}
