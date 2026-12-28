import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TroubleVO, TroubleForm, TroubleQuery } from '@/api/enforcement/trouble/types';

/**
 * 查询执法检查隐患列表
 * @param query
 * @returns {*}
 */

export const listTrouble = (query?: TroubleQuery): AxiosPromise<TroubleVO[]> => {
  return request({
    url: '/enforcement/trouble/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法检查隐患详细
 * @param id
 */
export const getTrouble = (id: string | number): AxiosPromise<TroubleVO> => {
  return request({
    url: '/enforcement/trouble/' + id,
    method: 'get'
  });
};

/**
 * 新增执法检查隐患
 * @param data
 */
export const addTrouble = (data: TroubleForm) => {
  return request({
    url: '/enforcement/trouble',
    method: 'post',
    data: data
  });
};

/**
 * 修改执法检查隐患
 * @param data
 */
export const updateTrouble = (data: TroubleForm) => {
  return request({
    url: '/enforcement/trouble',
    method: 'put',
    data: data
  });
};

/**
 * 删除执法检查隐患
 * @param id
 */
export const delTrouble = (id: string | number | Array<string | number>) => {
  return request({
    url: '/enforcement/trouble/' + id,
    method: 'delete'
  });
};
