package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChexiaoweixiuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChexiaoweixiuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChexiaoweixiuView;


/**
 * 撤销维修
 *
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface ChexiaoweixiuService extends IService<ChexiaoweixiuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChexiaoweixiuVO> selectListVO(Wrapper<ChexiaoweixiuEntity> wrapper);
   	
   	ChexiaoweixiuVO selectVO(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);
   	
   	List<ChexiaoweixiuView> selectListView(Wrapper<ChexiaoweixiuEntity> wrapper);
   	
   	ChexiaoweixiuView selectView(@Param("ew") Wrapper<ChexiaoweixiuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChexiaoweixiuEntity> wrapper);

   	

}

