import request from '@/utils/request';
import { AxiosPromise } from 'axios';
/**
 * 查询作业票证统计报表
 * @param query
 * @returns {*}
 */

export const getTiktCountStatistics = (query?: any): AxiosPromise<any> => {
  return request({
    url: '/tikt/tiktCount/getStatistics',
    method: 'get',
    params: query
  });
};
/**
 * 获取作业票分页列表
 * @param query
 * @returns {*}
 */

export const getTiktCountList = (query?: any): AxiosPromise<any> => {
  return request({
    url: '/tikt/tiktCount/list',
    method: 'get',
    params: query
  });
};