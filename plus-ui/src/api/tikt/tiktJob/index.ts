import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktJobVO, TiktJobForm, TiktJobQuery } from '@/api/tikt/tiktJob/types';

/**
 * 查询特殊作业活动信息列表
 * @param query
 * @returns {*}
 */

export const listTiktJob = (query?: TiktJobQuery): AxiosPromise<TiktJobVO[]> => {
  return request({
    url: '/tikt/tiktJob/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询特殊作业活动信息列表（全部）
 * @param query
 * @returns {*}
 */

export const listAllTiktJob = (query?: TiktJobQuery): AxiosPromise<TiktJobVO[]> => {
  return request({
    url: '/tikt/tiktJob/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询特殊作业活动信息详细
 * @param id
 */
export const getTiktJob = (id: string | number): AxiosPromise<TiktJobVO> => {
  return request({
    url: '/tikt/tiktJob/' + id,
    method: 'get'
  });
};

/**
 * 新增特殊作业活动信息
 * @param data
 */
export const addTiktJob = (data: TiktJobForm) => {
  return request({
    url: '/tikt/tiktJob',
    method: 'post',
    data: data
  });
};

/**
 * 修改特殊作业活动信息
 * @param data
 */
export const updateTiktJob = (data: TiktJobForm) => {
  return request({
    url: '/tikt/tiktJob',
    method: 'put',
    data: data
  });
};

/**
 * 删除特殊作业活动信息
 * @param id
 */
export const delTiktJob = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktJob/' + id,
    method: 'delete'
  });
};
