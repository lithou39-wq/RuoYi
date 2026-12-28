import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkSpaceVO, TitkSpaceForm, TitkSpaceQuery } from '@/api/tikt/titkSpace/types';

/**
 * 查询受限空间安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkSpace = (query?: TitkSpaceQuery): AxiosPromise<TitkSpaceVO[]> => {
  return request({
    url: '/tikt/titkSpace/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询受限空间安全作业票列表（全部）
 */
export const listAllTitkSpace = (query?: TitkSpaceQuery): AxiosPromise<TitkSpaceVO[]> => {
  return request({
    url: '/tikt/titkSpace/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询受限空间安全作业票详细
 * @param id
 */
export const getTitkSpace = (id: string | number): AxiosPromise<TitkSpaceVO> => {
  return request({
    url: '/tikt/titkSpace/' + id,
    method: 'get'
  });
};

/**
 * 新增受限空间安全作业票
 * @param data
 */
export const addTitkSpace = (data: TitkSpaceForm) => {
  return request({
    url: '/tikt/titkSpace',
    method: 'post',
    data: data
  });
};

/**
 * 修改受限空间安全作业票
 * @param data
 */
export const updateTitkSpace = (data: TitkSpaceForm) => {
  return request({
    url: '/tikt/titkSpace',
    method: 'put',
    data: data
  });
};

/**
 * 删除受限空间安全作业票
 * @param id
 */
export const delTitkSpace = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkSpace/' + id,
    method: 'delete'
  });
};