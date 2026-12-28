import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RoutePlanningVO, RoutePlanningForm, RoutePlanningQuery } from '@/api/closed/routePlanning/types';

/**
 * 查询路线规划列表
 * @param query
 * @returns {*}
 */

export const listRoutePlanning = (query?: RoutePlanningQuery): AxiosPromise<RoutePlanningVO[]> => {
  return request({
    url: '/closed/routePlanning/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询路线规划详细
 * @param id
 */
export const getRoutePlanning = (id: string | number): AxiosPromise<RoutePlanningVO> => {
  return request({
    url: '/closed/routePlanning/' + id,
    method: 'get'
  });
};

/**
 * 新增路线规划
 * @param data
 */
export const addRoutePlanning = (data: RoutePlanningForm) => {
  return request({
    url: '/closed/routePlanning',
    method: 'post',
    data: data
  });
};

/**
 * 修改路线规划
 * @param data
 */
export const updateRoutePlanning = (data: RoutePlanningForm) => {
  return request({
    url: '/closed/routePlanning',
    method: 'put',
    data: data
  });
};

/**
 * 删除路线规划
 * @param id
 */
export const delRoutePlanning = (id: string | number | Array<string | number>) => {
  return request({
    url: '/closed/routePlanning/' + id,
    method: 'delete'
  });
};
