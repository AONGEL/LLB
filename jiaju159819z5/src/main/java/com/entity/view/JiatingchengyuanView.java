package com.entity.view;

import com.entity.JiatingchengyuanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 家庭成员
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-19 15:57:36
 */
@TableName("jiatingchengyuan")
public class JiatingchengyuanView  extends JiatingchengyuanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiatingchengyuanView(){
	}
 
 	public JiatingchengyuanView(JiatingchengyuanEntity jiatingchengyuanEntity){
 	try {
			BeanUtils.copyProperties(this, jiatingchengyuanEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
