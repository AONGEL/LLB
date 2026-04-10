package com.entity.model;

import com.entity.ChangjingchufaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 场景触发
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public class ChangjingchufaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 设备类型
	 */
	
	private String shebeileixing;
		
	/**
	 * 型号
	 */
	
	private String xinghao;
		
	/**
	 * 场景名称
	 */
	
	private String changjingmingcheng;
		
	/**
	 * 联动动作
	 */
	
	private String liandongdongzuo;
		
	/**
	 * 联动指令
	 */
	
	private String liandongzhiling;
		
	/**
	 * 触发时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date chufashijian;
		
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
				
	
	/**
	 * 设置：设备类型
	 */
	 
	public void setShebeileixing(String shebeileixing) {
		this.shebeileixing = shebeileixing;
	}
	
	/**
	 * 获取：设备类型
	 */
	public String getShebeileixing() {
		return shebeileixing;
	}
				
	
	/**
	 * 设置：型号
	 */
	 
	public void setXinghao(String xinghao) {
		this.xinghao = xinghao;
	}
	
	/**
	 * 获取：型号
	 */
	public String getXinghao() {
		return xinghao;
	}
				
	
	/**
	 * 设置：场景名称
	 */
	 
	public void setChangjingmingcheng(String changjingmingcheng) {
		this.changjingmingcheng = changjingmingcheng;
	}
	
	/**
	 * 获取：场景名称
	 */
	public String getChangjingmingcheng() {
		return changjingmingcheng;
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
				
	
	/**
	 * 设置：触发时间
	 */
	 
	public void setChufashijian(Date chufashijian) {
		this.chufashijian = chufashijian;
	}
	
	/**
	 * 获取：触发时间
	 */
	public Date getChufashijian() {
		return chufashijian;
	}
				
	
	/**
	 * 设置：设备图片
	 */
	 
	public void setShebeitupian(String shebeitupian) {
		this.shebeitupian = shebeitupian;
	}
	
	/**
	 * 获取：设备图片
	 */
	public String getShebeitupian() {
		return shebeitupian;
	}
				
	
	/**
	 * 设置：成员账号
	 */
	 
	public void setChengyuanzhanghao(String chengyuanzhanghao) {
		this.chengyuanzhanghao = chengyuanzhanghao;
	}
	
	/**
	 * 获取：成员账号
	 */
	public String getChengyuanzhanghao() {
		return chengyuanzhanghao;
	}
				
	
	/**
	 * 设置：成员姓名
	 */
	 
	public void setChengyuanxingming(String chengyuanxingming) {
		this.chengyuanxingming = chengyuanxingming;
	}
	
	/**
	 * 获取：成员姓名
	 */
	public String getChengyuanxingming() {
		return chengyuanxingming;
	}
				
	
	/**
	 * 设置：访客账号
	 */
	 
	public void setFangkezhanghao(String fangkezhanghao) {
		this.fangkezhanghao = fangkezhanghao;
	}
	
	/**
	 * 获取：访客账号
	 */
	public String getFangkezhanghao() {
		return fangkezhanghao;
	}
				
	
	/**
	 * 设置：访客姓名
	 */
	 
	public void setFangkexingming(String fangkexingming) {
		this.fangkexingming = fangkexingming;
	}
	
	/**
	 * 获取：访客姓名
	 */
	public String getFangkexingming() {
		return fangkexingming;
	}
			
}
