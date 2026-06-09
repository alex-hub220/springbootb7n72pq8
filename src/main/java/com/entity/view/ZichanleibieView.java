package com.entity.view;

import com.entity.ZichanleibieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 资产类别
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@TableName("zichanleibie")
public class ZichanleibieView  extends ZichanleibieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZichanleibieView(){
	}
 
 	public ZichanleibieView(ZichanleibieEntity zichanleibieEntity){
 	try {
			BeanUtils.copyProperties(this, zichanleibieEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
