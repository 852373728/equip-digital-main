package com.jiujie.equip.util;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PageCondition<T,C> extends Page<T> {
    private C condition;

    public PageCondition(long current, long size) {
        super(current, size, 0L);
    }

    public static <T,C> PageCondition<T,C> noPage(){
        return new PageCondition<>(1,-1);
    }
}
