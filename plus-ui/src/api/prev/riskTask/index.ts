import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskTaskVO, RiskTaskForm, RiskTaskQuery } from '@/api/prev/riskTask/types';

/**
 * 查询隐患排查任务数据列表
 * @param query
 * @returns {*}
 */

export const listRiskTask = (query?: RiskTaskQuery): AxiosPromise<RiskTaskVO[]> => {
  return request({
    url: '/prev/riskTask/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患排查任务数据列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskTask = (query?: RiskTaskQuery): AxiosPromise<RiskTaskVO[]> => {
  return request({
    url: '/prev/riskTask/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询隐患排查任务数据详细
 * @param id
 */
export const getRiskTask = (id: string | number): AxiosPromise<RiskTaskVO> => {
  return request({
    url: '/prev/riskTask/' + id,
    method: 'get'
  });
};

/**
 * 新增隐患排查任务数据
 * @param data
 */
export const addRiskTask = (data: RiskTaskForm) => {
  return request({
    url: '/prev/riskTask',
    method: 'post',
    data: data
  });
};

/**
 * 修改隐患排查任务数据
 * @param data
 */
export const updateRiskTask = (data: RiskTaskForm) => {
  return request({
    url: '/prev/riskTask',
    method: 'put',
    data: data
  });
};

/**
 * 删除隐患排查任务数据
 * @param id
 */
export const delRiskTask = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskTask/' + id,
    method: 'delete'
  });
};

/**
 * 修改隐患排查任务状态
 * @param ids
 * @param status
 */
export const changeTaskStatus = (ids: string | number | Array<string | number>, status: string | number) => {
  const _ids = Array.isArray(ids) ? ids.join(',') : ids;
  return request({
    url: `/prev/riskTask/${_ids}/${status}`,
    method: 'put'
  });
};
