import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktCheckRecordVO, TiktCheckRecordForm, TiktCheckRecordQuery } from '@/api/tikt/tiktCheckRecord/types';

/**
 * 查询作业票抽查记录列表
 * @param query
 * @returns {*}
 */

export const listTiktCheckRecord = (query?: TiktCheckRecordQuery): AxiosPromise<TiktCheckRecordVO[]> => {
  return request({
    url: '/tikt/tiktCheckRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询作业票抽查记录详细
 * @param id
 */
export const getTiktCheckRecord = (id: string | number): AxiosPromise<TiktCheckRecordVO> => {
  return request({
    url: '/tikt/tiktCheckRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增作业票抽查记录
 * @param data
 */
export const addTiktCheckRecord = (data: TiktCheckRecordForm) => {
  return request({
    url: '/tikt/tiktCheckRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改作业票抽查记录
 * @param data
 */
export const updateTiktCheckRecord = (data: TiktCheckRecordForm) => {
  return request({
    url: '/tikt/tiktCheckRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除作业票抽查记录
 * @param id
 */
export const delTiktCheckRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktCheckRecord/' + id,
    method: 'delete'
  });
};
