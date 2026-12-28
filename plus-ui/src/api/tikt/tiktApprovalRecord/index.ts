import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktApprovalRecordVO, TiktApprovalRecordForm, TiktApprovalRecordQuery } from '@/api/tikt/tiktApprovalRecord/types';

/**
 * 查询审批流转记录列表
 * @param query
 * @returns {*}
 */

export const listTiktApprovalRecord = (query?: TiktApprovalRecordQuery): AxiosPromise<TiktApprovalRecordVO[]> => {
  return request({
    url: '/tikt/tiktApprovalRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询审批流转记录详细
 * @param id
 */
export const getTiktApprovalRecord = (id: string | number): AxiosPromise<TiktApprovalRecordVO> => {
  return request({
    url: '/tikt/tiktApprovalRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增审批流转记录
 * @param data
 */
export const addTiktApprovalRecord = (data: TiktApprovalRecordForm) => {
  return request({
    url: '/tikt/tiktApprovalRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改审批流转记录
 * @param data
 */
export const updateTiktApprovalRecord = (data: TiktApprovalRecordForm) => {
  return request({
    url: '/tikt/tiktApprovalRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除审批流转记录
 * @param id
 */
export const delTiktApprovalRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktApprovalRecord/' + id,
    method: 'delete'
  });
};

/**
 * 提交审批流转
 * @param data
 */
export const batchAddTiktApprovalRecord = (data: any) => {
  return request({
    url: '/tikt/tiktApprovalRecord/batchAdd',
    method: 'post',
    data: data
  });
};
