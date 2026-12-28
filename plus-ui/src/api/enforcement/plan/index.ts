import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PlanVO, PlanForm, PlanQuery } from '@/api/enforcement/plan/types';

/**
 * 查询执法检查计划列表
 * @param query
 * @returns {*}
 */

export const listPlan = (query?: PlanQuery): AxiosPromise<PlanVO[]> => {
  return request({
    url: '/enforcement/plan/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法检查计划列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllPlan = (query?: PlanQuery): AxiosPromise<PlanVO[]> => {
  return request({
    url: '/enforcement/plan/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法检查计划详细
 * @param id
 */
export const getPlan = (id: string | number): AxiosPromise<PlanVO> => {
  return request({
    url: '/enforcement/plan/' + id,
    method: 'get'
  });
};

/**
 * 新增执法检查计划
 * @param data
 */
export const addPlan = (data: PlanForm) => {
  return request({
    url: '/enforcement/plan',
    method: 'post',
    data: data
  });
};

/**
 * 修改执法检查计划
 * @param data
 */
export const updatePlan = (data: PlanForm) => {
  return request({
    url: '/enforcement/plan',
    method: 'put',
    data: data
  });
};

/**
 * 删除执法检查计划
 * @param id
 */
export const delPlan = (id: string | number | Array<string | number>) => {
  return request({
    url: '/enforcement/plan/' + id,
    method: 'delete'
  });
};
