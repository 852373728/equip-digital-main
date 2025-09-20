package com.jiujie.equip.util;

import org.springframework.beans.BeanUtils;

import java.util.*;

/**
 * @date 2022/9/14
 */
public class BeanCopy extends BeanUtils{


    public static <T> List<T> createNewList(Collection<? extends Object> sourceList, Class<T> targetClass){
        List<T> list = new ArrayList<>(sourceList.size());
        for (Object o : sourceList) {
            try {
                T t = targetClass.newInstance();
                BeanUtils.copyProperties(o,t);
                list.add(t);
            } catch (InstantiationException | IllegalAccessException e) {
                e.printStackTrace();
            }

        }
        return list;
    }

    public static <T> Set<T> createNewSet(List<? extends Object> sourceList, Class<T> targetClass){
        Set<T> set = new LinkedHashSet<>(sourceList.size());
        for (Object o : sourceList) {
            try {
                T t = targetClass.newInstance();
                BeanUtils.copyProperties(o,t);
                set.add(t);
            } catch (InstantiationException | IllegalAccessException e) {
                e.printStackTrace();
            }

        }
        return set;
    }


    public static <T> T copyToNewBean(Object source, Class<T> targetClass){
        T t = null;
        try {
            t = targetClass.newInstance();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        BeanUtils.copyProperties(source,t);
        return t;
    }



}
