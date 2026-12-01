package com.hoang.common;
import com.hoang.common.Validate;

public final class Validate{
    private Validate() {}
    public static long requiredPositive(long value, String name){
        if (value<=0){
            throw new IllegalArgumentException(name+"must be > 0, got "+ value);
            
        }
        return value;
    }
    public static String requiredNonBlank(String value,String name){
        if (value == null || value.isBlank()){
            throw new IllegalArgumentException(name+"must be non blank");
        }
        return value;
    }
}