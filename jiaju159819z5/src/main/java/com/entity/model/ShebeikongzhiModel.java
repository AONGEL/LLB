package com.entity.model;

import com.entity.ShebeikongzhiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 设备控制
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
public class ShebeikongzhiModel  implements Serializable {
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
	 * 设置：灯光开关
	 */
	 
	public void setDengguangkaiguan(String dengguangkaiguan) {
		this.dengguangkaiguan = dengguangkaiguan;
	}
	
	/**
	 * 获取：灯光开关
	 */
	public String getDengguangkaiguan() {
		return dengguangkaiguan;
	}
				
	
	/**
	 * 设置：温度调节
	 */
	 
	public void setWendudiaojie(String wendudiaojie) {
		this.wendudiaojie = wendudiaojie;
	}
	
	/**
	 * 获取：温度调节
	 */
	public String getWendudiaojie() {
		return wendudiaojie;
	}
				
	
	/**
	 * 设置：运行时间
	 */
	 
	public void setYunxingshijian(Date yunxingshijian) {
		this.yunxingshijian = yunxingshijian;
	}
	
	/**
	 * 获取：运行时间
	 */
	public Date getYunxingshijian() {
		return yunxingshijian;
	}
				
	
	/**
	 * 设置：停止时间
	 */
	 
	public void setTingzhishijian(Date tingzhishijian) {
		this.tingzhishijian = tingzhishijian;
	}
	
	/**
	 * 获取：停止时间
	 */
	public Date getTingzhishijian() {
		return tingzhishijian;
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
