import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkHighVO, TitkHighForm, TitkHighQuery } from '@/api/tikt/titkHigh/types';

/**
 * 查询高处安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkHigh = (query?: TitkHighQuery): AxiosPromise<TitkHighVO[]> => {
  return request({
    url: '/tikt/titkHigh/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询高处安全作业票列表（全部）
 */
export const listAllTitkHigh = (query?: TitkHighQuery): AxiosPromise<TitkHighVO[]> => {
  return request({
    url: '/tikt/titkHigh/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询高处安全作业票详细
 * @param id
 */
export const getTitkHigh = (id: string | number): AxiosPromise<TitkHighVO> => {
  return request({
    url: '/tikt/titkHigh/' + id,
    method: 'get'
  });
};

/**
 * 新增高处安全作业票
 * @param data
 */
export const addTitkHigh = (data: TitkHighForm) => {
  return request({
    url: '/tikt/titkHigh',
    method: 'post',
    data: data
  });
};

/**
 * 修改高处安全作业票
 * @param data
 */
export const updateTitkHigh = (data: TitkHighForm) => {
  return request({
    url: '/tikt/titkHigh',
    method: 'put',
    data: data
  });
};

/**
 * 删除高处安全作业票
 * @param id
 */
export const delTitkHigh = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkHigh/' + id,
    method: 'delete'
  });
};