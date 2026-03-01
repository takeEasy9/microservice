package com.microservice.common.cache.spi;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 通用缓存操作接口
 * @createDate 2026/3/1 9:58
 * @since 1.0.0
 */
public interface Cache {
    // -------------------------- 基础操作 --------------------------
    /**
     * 获取缓存值
     *
     * @param key   缓存键
     * @param clazz 返回值类型
     * @param <T>   泛型类型
     * @return 缓存值，不存在则返回null
     */
    <T> T get(String key, Class<T> clazz);

    /**
     * 设置缓存值（默认过期时间）
     *
     * @param key   缓存键
     * @param value 缓存值
     * @return 操作成功返回true，否则false
     */
    boolean set(String key, Object value);

    /**
     * 设置缓存值（指定过期时间）
     *
     * @param key     缓存键
     * @param value   缓存值
     * @param timeout 过期时长
     * @param unit    时间单位
     * @return 操作成功返回true，否则false
     */
    boolean set(String key, Object value, long timeout, TimeUnit unit);

    /**
     * 删除缓存
     *
     * @param key 缓存键
     * @return 操作成功返回true，否则false
     */
    boolean delete(String key);

    /**
     * 判断缓存是否存在
     *
     * @param key 缓存键
     * @return 存在返回true，否则false
     */
    boolean exists(String key);

    // -------------------------- 批量操作 --------------------------

    /**
     * 批量获取缓存值
     *
     * @param keys  缓存键集合
     * @param clazz 返回值类型
     * @param <T>   泛型类型
     * @return 键值对映射（不存在的key对应null）
     */
    <T> Map<String, T> getBatch(Collection<String> keys, Class<T> clazz);

    /**
     * 批量设置缓存值（默认过期时间）
     *
     * @param keyValueMap 键值对映射
     * @return 操作成功返回true，否则false
     */
    boolean setBatch(Map<String, Object> keyValueMap);

    /**
     * 批量设置缓存值（指定过期时间）
     *
     * @param keyValueMap 键值对映射
     * @param timeout     过期时长
     * @param unit        时间单位
     * @return 操作成功返回true，否则false
     */
    boolean setBatch(Map<String, Object> keyValueMap, long timeout, TimeUnit unit);

    /**
     * 批量删除缓存
     *
     * @param keys 缓存键集合
     * @return 操作成功返回true，否则false
     */
    boolean deleteBatch(Collection<String> keys);

    // -------------------------- 高级操作 --------------------------

    /**
     * 原子递增（适用于计数器场景）
     *
     * @param key   缓存键
     * @param delta 递增步长（正数递增，负数递减）
     * @return 递增后的值，操作失败返回-1
     */
    long increment(String key, long delta);

    /**
     * 设置缓存（仅当key不存在时生效）
     *
     * @param key     缓存键
     * @param value   缓存值
     * @param timeout 过期时长
     * @param unit    时间单位
     * @return 设置成功返回true，否则false
     */
    boolean setIfAbsent(String key, Object value, long timeout, TimeUnit unit);

    /**
     * 更新缓存过期时间
     *
     * @param key     缓存键
     * @param timeout 新的过期时长
     * @param unit    时间单位
     * @return 更新成功返回true，否则false
     */
    boolean expire(String key, long timeout, TimeUnit unit);

    // -------------------------- 新增场景 --------------------------

    /**
     * 获取缓存值，若不存在则从数据源加载并写入缓存（缓存穿透防护）
     *
     * @param key     缓存键
     * @param clazz   返回值类型
     * @param loader  数据源加载函数
     * @param timeout 过期时长
     * @param unit    时间单位
     * @param <T>     泛型类型
     * @return 缓存值或加载后的值
     */
    <T> T getWithLoad(String key, Class<T> clazz, Function<String, T> loader, long timeout, TimeUnit unit);

    /**
     * 更新缓存值（仅当key存在时生效）
     *
     * @param key     缓存键
     * @param value   新的缓存值
     * @param timeout 新的过期时长
     * @param unit    时间单位
     * @return 更新成功返回true，否则false
     */
    boolean update(String key, Object value, long timeout, TimeUnit unit);

    /**
     * 获取缓存剩余过期时间
     *
     * @param key  缓存键
     * @param unit 时间单位
     * @return 剩余过期时间，不存在则返回-1
     */
    long getExpire(String key, TimeUnit unit);

    /**
     * 清空所有缓存（谨慎使用）
     *
     * @return 操作成功返回true，否则false
     */
    boolean clear();

    /**
     * 设置缓存命名空间（避免键冲突）
     *
     * @param namespace 命名空间
     */
    void setNamespace(String namespace);

    /**
     * 获取缓存统计信息（如命中率、缓存大小）
     *
     * @return 统计信息映射
     */
    Map<String, Object> getStats();
}
