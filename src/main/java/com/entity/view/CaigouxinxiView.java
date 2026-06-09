package com.entity.view;

import com.entity.CaigouxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 采购信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
@TableName("caigouxinxi")
public class CaigouxinxiView  extends CaigouxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CaigouxinxiView(){
	}
 
 	public CaigouxinxiView(CaigouxinxiEntity caigouxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, caigouxinxiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
