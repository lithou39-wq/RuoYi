import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkElectricVO, TitkElectricForm, TitkElectricQuery } from '@/api/tikt/titkElectric/types';

/**
 * 查询临时用电安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkElectric = (query?: TitkElectricQuery): AxiosPromise<TitkElectricVO[]> => {
  return request({
    url: '/tikt/titkElectric/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询临时用电安全作业票列表（全部）
 */
export const listAllTitkElectric = (query?: TitkElectricQuery): AxiosPromise<TitkElectricVO[]> => {
  return request({
    url: '/tikt/titkElectric/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询临时用电安全作业票详细
 * @param id
 */
export const getTitkElectric = (id: string | number): AxiosPromise<TitkElectricVO> => {
  return request({
    url: '/tikt/titkElectric/' + id,
    method: 'get'
  });
};

/**
 * 新增临时用电安全作业票
 * @param data
 */
export const addTitkElectric = (data: TitkElectricForm) => {
  return request({
    url: '/tikt/titkElectric',
    method: 'post',
    data: data
  });
};

/**
 * 修改临时用电安全作业票
 * @param data
 */
export const updateTitkElectric = (data: TitkElectricForm) => {
  return request({
    url: '/tikt/titkElectric',
    method: 'put',
    data: data
  });
};

/**
 * 删除临时用电安全作业票
 * @param id
 */
export const delTitkElectric = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkElectric/' + id,
    method: 'delete'
  });
};