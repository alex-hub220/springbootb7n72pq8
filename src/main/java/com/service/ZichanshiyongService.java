package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZichanshiyongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZichanshiyongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZichanshiyongView;


/**
 * 资产使用
 *
 * @author 
 * @email 
 * @date 2026-03-29 21:21:52
 */
public interface ZichanshiyongService extends IService<ZichanshiyongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZichanshiyongVO> selectListVO(Wrapper<ZichanshiyongEntity> wrapper);
   	
   	ZichanshiyongVO selectVO(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);
   	
   	List<ZichanshiyongView> selectListView(Wrapper<ZichanshiyongEntity> wrapper);
   	
   	ZichanshiyongView selectView(@Param("ew") Wrapper<ZichanshiyongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZichanshiyongEntity> wrapper);

   	

}

