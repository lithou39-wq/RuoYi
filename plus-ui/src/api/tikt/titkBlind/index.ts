import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkBlindVO, TitkBlindForm, TitkBlindQuery } from '@/api/tikt/titkBlind/types';

/**
 * 查询盲板抽堵安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkBlind = (query?: TitkBlindQuery): AxiosPromise<TitkBlindVO[]> => {
  return request({
    url: '/tikt/titkBlind/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询盲板抽堵安全作业票列表（全部）
 */
export const listAllTitkBlind = (query?: TitkBlindQuery): AxiosPromise<TitkBlindVO[]> => {
  return request({
    url: '/tikt/titkBlind/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询盲板抽堵安全作业票详细
 * @param id
 */
export const getTitkBlind = (id: string | number): AxiosPromise<TitkBlindVO> => {
  return request({
    url: '/tikt/titkBlind/' + id,
    method: 'get'
  });
};

/**
 * 新增盲板抽堵安全作业票
 * @param data
 */
export const addTitkBlind = (data: TitkBlindForm) => {
  return request({
    url: '/tikt/titkBlind',
    method: 'post',
    data: data
  });
};

/**
 * 修改盲板抽堵安全作业票
 * @param data
 */
export const updateTitkBlind = (data: TitkBlindForm) => {
  return request({
    url: '/tikt/titkBlind',
    method: 'put',
    data: data
  });
};

/**
 * 删除盲板抽堵安全作业票
 * @param id
 */
export const delTitkBlind = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkBlind/' + id,
    method: 'delete'
  });
};