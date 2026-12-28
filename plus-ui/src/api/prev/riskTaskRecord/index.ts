import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskTaskRecordVO, RiskTaskRecordForm, RiskTaskRecordQuery } from '@/api/prev/riskTaskRecord/types';

/**
 * 查询隐患排查记录列表
 * @param query
 * @returns {*}
 */

export const listRiskTaskRecord = (query?: RiskTaskRecordQuery): AxiosPromise<RiskTaskRecordVO[]> => {
  return request({
    url: '/prev/riskTaskRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患排查记录列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskTaskRecord = (query?: RiskTaskRecordQuery): AxiosPromise<RiskTaskRecordVO[]> => {
  return request({
    url: '/prev/riskTaskRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患排查记录详细
 * @param id
 */
export const getRiskTaskRecord = (id: string | number): AxiosPromise<RiskTaskRecordVO> => {
  return request({
    url: '/prev/riskTaskRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增隐患排查记录
 * @param data
 */
export const addRiskTaskRecord = (data: RiskTaskRecordForm) => {
  return request({
    url: '/prev/riskTaskRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改隐患排查记录
 * @param data
 */
export const updateRiskTaskRecord = (data: RiskTaskRecordForm) => {
  return request({
    url: '/prev/riskTaskRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除隐患排查记录
 * @param id
 */
export const delRiskTaskRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskTaskRecord/' + id,
    method: 'delete'
  });
};
