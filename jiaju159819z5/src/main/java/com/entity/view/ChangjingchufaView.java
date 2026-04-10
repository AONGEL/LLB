package com.entity.view;

import com.entity.ChangjingchufaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 场景触发
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-19 15:57:37
 */
@TableName("changjingchufa")
public class ChangjingchufaView  extends ChangjingchufaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChangjingchufaView(){
	}
 
 	public ChangjingchufaView(ChangjingchufaEntity changjingchufaEntity){
 	try {
			BeanUtils.copyProperties(this, changjingchufaEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
