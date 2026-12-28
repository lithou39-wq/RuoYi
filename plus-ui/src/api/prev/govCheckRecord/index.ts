import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { GovCheckRecordVO, GovCheckRecordForm, GovCheckRecordQuery } from '@/api/prev/govCheckRecord/types';

/**
 * 查询专项检查记录列表
 * @param query
 * @returns {*}
 */

export const listGovCheckRecord = (query?: GovCheckRecordQuery): AxiosPromise<GovCheckRecordVO[]> => {
  return request({
    url: '/prev/govCheckRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询专项检查记录列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllGovCheckRecord = (query?: GovCheckRecordQuery): AxiosPromise<GovCheckRecordVO[]> => {
  return request({
    url: '/prev/govCheckRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询专项检查记录详细
 * @param id
 */
export const getGovCheckRecord = (id: string | number): AxiosPromise<GovCheckRecordVO> => {
  return request({
    url: '/prev/govCheckRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增专项检查记录
 * @param data
 */
export const addGovCheckRecord = (data: GovCheckRecordForm) => {
  return request({
    url: '/prev/govCheckRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改专项检查记录
 * @param data
 */
export const updateGovCheckRecord = (data: GovCheckRecordForm) => {
  return request({
    url: '/prev/govCheckRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除专项检查记录
 * @param id
 */
export const delGovCheckRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/govCheckRecord/' + id,
    method: 'delete'
  });
};
