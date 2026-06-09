package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QuxiaobaofeiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.QuxiaobaofeiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QuxiaobaofeiView;


/**
 * 取消报废
 *
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface QuxiaobaofeiService extends IService<QuxiaobaofeiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QuxiaobaofeiVO> selectListVO(Wrapper<QuxiaobaofeiEntity> wrapper);
   	
   	QuxiaobaofeiVO selectVO(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);
   	
   	List<QuxiaobaofeiView> selectListView(Wrapper<QuxiaobaofeiEntity> wrapper);
   	
   	QuxiaobaofeiView selectView(@Param("ew") Wrapper<QuxiaobaofeiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QuxiaobaofeiEntity> wrapper);

   	

}

