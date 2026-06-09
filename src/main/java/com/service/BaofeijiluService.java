package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BaofeijiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BaofeijiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BaofeijiluView;


/**
 * 报废记录
 *
 * @author 
 * @email 
 * @date 2026-03-29 21:21:53
 */
public interface BaofeijiluService extends IService<BaofeijiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BaofeijiluVO> selectListVO(Wrapper<BaofeijiluEntity> wrapper);
   	
   	BaofeijiluVO selectVO(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);
   	
   	List<BaofeijiluView> selectListView(Wrapper<BaofeijiluEntity> wrapper);
   	
   	BaofeijiluView selectView(@Param("ew") Wrapper<BaofeijiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BaofeijiluEntity> wrapper);

   	

}

