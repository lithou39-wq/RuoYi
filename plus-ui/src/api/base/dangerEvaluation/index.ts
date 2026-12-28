import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DangerEvaluationVO, DangerEvaluationForm, DangerEvaluationQuery } from '@/api/base/dangerEvaluation/types';

/**
 * 查询重大危险源评价/评估报告列表
 * @param query
 * @returns {*}
 */

export const listDangerEvaluation = (query?: DangerEvaluationQuery): AxiosPromise<DangerEvaluationVO[]> => {
  return request({
    url: '/base/dangerEvaluation/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重大危险源评价/评估报告列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDangerEvaluation = (query?: DangerEvaluationQuery): AxiosPromise<DangerEvaluationVO[]> => {
  return request({
    url: '/base/dangerEvaluation/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询重大危险源评价/评估报告详细
 * @param id
 */
export const getDangerEvaluation = (id: string | number): AxiosPromise<DangerEvaluationVO> => {
  return request({
    url: '/base/dangerEvaluation/' + id,
    method: 'get'
  });
};

/**
 * 新增重大危险源评价/评估报告
 * @param data
 */
export const addDangerEvaluation = (data: DangerEvaluationForm) => {
  return request({
    url: '/base/dangerEvaluation',
    method: 'post',
    data: data
  });
};

/**
 * 修改重大危险源评价/评估报告
 * @param data
 */
export const updateDangerEvaluation = (data: DangerEvaluationForm) => {
  return request({
    url: '/base/dangerEvaluation',
    method: 'put',
    data: data
  });
};

/**
 * 删除重大危险源评价/评估报告
 * @param id
 */
export const delDangerEvaluation = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/dangerEvaluation/' + id,
    method: 'delete'
  });
};
