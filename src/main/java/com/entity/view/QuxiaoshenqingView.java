package com.entity.view;

import com.entity.QuxiaoshenqingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 取消申请
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
@TableName("quxiaoshenqing")
public class QuxiaoshenqingView  extends QuxiaoshenqingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public QuxiaoshenqingView(){
	}
 
 	public QuxiaoshenqingView(QuxiaoshenqingEntity quxiaoshenqingEntity){
 	try {
			BeanUtils.copyProperties(this, quxiaoshenqingEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
