package com.entity.view;

import com.entity.ShebeikongzhiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 设备控制
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@TableName("shebeikongzhi")
public class ShebeikongzhiView  extends ShebeikongzhiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShebeikongzhiView(){
	}
 
 	public ShebeikongzhiView(ShebeikongzhiEntity shebeikongzhiEntity){
 	try {
			BeanUtils.copyProperties(this, shebeikongzhiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
