import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TitkBreakerVO, TitkBreakerForm, TitkBreakerQuery } from '@/api/tikt/titkBreaker/types';

/**
 * 查询断路安全作业票列表
 * @param query
 * @returns {*}
 */

export const listTitkBreaker = (query?: TitkBreakerQuery): AxiosPromise<TitkBreakerVO[]> => {
  return request({
    url: '/tikt/titkBreaker/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询断路安全作业票列表（全部）
 */
export const listAllTitkBreaker = (query?: TitkBreakerQuery): AxiosPromise<TitkBreakerVO[]> => {
  return request({
    url: '/tikt/titkBreaker/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询断路安全作业票详细
 * @param id
 */
export const getTitkBreaker = (id: string | number): AxiosPromise<TitkBreakerVO> => {
  return request({
    url: '/tikt/titkBreaker/' + id,
    method: 'get'
  });
};

/**
 * 新增断路安全作业票
 * @param data
 */
export const addTitkBreaker = (data: TitkBreakerForm) => {
  return request({
    url: '/tikt/titkBreaker',
    method: 'post',
    data: data
  });
};

/**
 * 修改断路安全作业票
 * @param data
 */
export const updateTitkBreaker = (data: TitkBreakerForm) => {
  return request({
    url: '/tikt/titkBreaker',
    method: 'put',
    data: data
  });
};

/**
 * 删除断路安全作业票
 * @param id
 */
export const delTitkBreaker = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/titkBreaker/' + id,
    method: 'delete'
  });
};