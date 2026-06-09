package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.PandianjiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.PandianjiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.PandianjiluView;


/**
 * 盘点记录
 *
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface PandianjiluService extends IService<PandianjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PandianjiluVO> selectListVO(Wrapper<PandianjiluEntity> wrapper);
   	
   	PandianjiluVO selectVO(@Param("ew") Wrapper<PandianjiluEntity> wrapper);
   	
   	List<PandianjiluView> selectListView(Wrapper<PandianjiluEntity> wrapper);
   	
   	PandianjiluView selectView(@Param("ew") Wrapper<PandianjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PandianjiluEntity> wrapper);

   	

}

