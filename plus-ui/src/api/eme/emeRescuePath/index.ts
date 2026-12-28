import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeRescuePathVO, EmeRescuePathForm, EmeRescuePathQuery } from '@/api/eme/emeRescuePath/types';

/**
 * 查询应急救援路径列表
 * @param query
 * @returns {*}
 */

export const listEmeRescuePath = (query?: EmeRescuePathQuery): AxiosPromise<EmeRescuePathVO[]> => {
  return request({
    url: '/eme/emeRescuePath/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急救援路径详细
 * @param id
 */
export const getEmeRescuePath = (id: string | number): AxiosPromise<EmeRescuePathVO> => {
  return request({
    url: '/eme/emeRescuePath/' + id,
    method: 'get'
  });
};

/**
 * 新增应急救援路径
 * @param data
 */
export const addEmeRescuePath = (data: EmeRescuePathForm) => {
  return request({
    url: '/eme/emeRescuePath',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急救援路径
 * @param data
 */
export const updateEmeRescuePath = (data: EmeRescuePathForm) => {
  return request({
    url: '/eme/emeRescuePath',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急救援路径
 * @param id
 */
export const delEmeRescuePath = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeRescuePath/' + id,
    method: 'delete'
  });
};
