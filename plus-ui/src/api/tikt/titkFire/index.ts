import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkFireVO, TitkFireForm, TitkFireQuery } from '@/api/tikt/titkFire/types';

/**
 * 查询动火安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkFire = (query?: TitkFireQuery): AxiosPromise<TitkFireVO[]> => {
  return request({
    url: '/tikt/titkFire/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询动火安全作业票列表（全部）
 */
export const listAllTitkFire = (query?: TitkFireQuery): AxiosPromise<TitkFireVO[]> => {
  return request({
    url: '/tikt/titkFire/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询动火安全作业票详细
 * @param id
 */
export const getTitkFire = (id: string | number): AxiosPromise<TitkFireVO> => {
  return request({
    url: '/tikt/titkFire/' + id,
    method: 'get'
  });
};

/**
 * 新增动火安全作业票
 * @param data
 */
export const addTitkFire = (data: TitkFireForm) => {
  return request({
    url: '/tikt/titkFire',
    method: 'post',
    data: data
  });
};

/**
 * 修改动火安全作业票
 * @param data
 */
export const updateTitkFire = (data: TitkFireForm) => {
  return request({
    url: '/tikt/titkFire',
    method: 'put',
    data: data
  });
};

/**
 * 删除动火安全作业票
 * @param id
 */
export const delTitkFire = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkFire/' + id,
    method: 'delete'
  });
};