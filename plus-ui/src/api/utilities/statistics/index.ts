import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { StatisticsVO, StatisticsForm, StatisticsQuery } from '@/api/utilities/statistics/types';

/**
 * 查询公用工程汇总统计数据列表
 * @param query
 * @returns {*}
 */

export const listStatistics = (query?: StatisticsQuery): AxiosPromise<StatisticsVO[]> => {
  return request({
    url: '/utilities/statistics/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程汇总统计数据详细
 * @param id
 */
export const getStatistics = (id: string | number): AxiosPromise<StatisticsVO> => {
  return request({
    url: '/utilities/statistics/' + id,
    method: 'get'
  });
};

/**
 * 新增公用工程汇总统计数据
 * @param data
 */
export const addStatistics = (data: StatisticsForm) => {
  return request({
    url: '/utilities/statistics',
    method: 'post',
    data: data
  });
};

/**
 * 修改公用工程汇总统计数据
 * @param data
 */
export const updateStatistics = (data: StatisticsForm) => {
  return request({
    url: '/utilities/statistics',
    method: 'put',
    data: data
  });
};

/**
 * 删除公用工程汇总统计数据
 * @param id
 */
export const delStatistics = (id: string | number | Array<string | number>) => {
  return request({
    url: '/utilities/statistics/' + id,
    method: 'delete'
  });
};
