import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktSafeMeasureVO, TiktSafeMeasureForm, TiktSafeMeasureQuery } from '@/api/tikt/tiktSafeMeasure/types';

/**
 * 查询安全措施清单列表
 * @param query
 * @returns {*}
 */

export const listTiktSafeMeasure = (query?: TiktSafeMeasureQuery): AxiosPromise<TiktSafeMeasureVO[]> => {
  return request({
    url: '/tikt/tiktSafeMeasure/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全措施清单详细
 * @param id
 */
export const getTiktSafeMeasure = (id: string | number): AxiosPromise<TiktSafeMeasureVO> => {
  return request({
    url: '/tikt/tiktSafeMeasure/' + id,
    method: 'get'
  });
};

/**
 * 新增安全措施清单
 * @param data
 */
export const addTiktSafeMeasure = (data: TiktSafeMeasureForm) => {
  return request({
    url: '/tikt/tiktSafeMeasure',
    method: 'post',
    data: data
  });
};

/**
 * 修改安全措施清单
 * @param data
 */
export const updateTiktSafeMeasure = (data: TiktSafeMeasureForm) => {
  return request({
    url: '/tikt/tiktSafeMeasure',
    method: 'put',
    data: data
  });
};

/**
 * 删除安全措施清单
 * @param id
 */
export const delTiktSafeMeasure = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktSafeMeasure/' + id,
    method: 'delete'
  });
};

/**
 * 提交安全措施清单
 * @param data
 */
export const batchAddTiktSafeMeasure = (data: any) => {
  return request({
    url: 'tikt/tiktSafeMeasure/batchAdd',
    method: 'post',
    data: data
  });
};
