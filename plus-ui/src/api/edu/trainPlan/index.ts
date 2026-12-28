import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TrainPlanVO, TrainPlanForm, TrainPlanQuery } from '@/api/edu/trainPlan/types';

/**
 * 查询安全教育培训列表
 * @param query
 * @returns {*}
 */

export const listTrainPlan = (query?: TrainPlanQuery): AxiosPromise<TrainPlanVO[]> => {
  return request({
    url: '/edu/trainPlan/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全教育培训列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllTrainPlan = (query?: TrainPlanQuery): AxiosPromise<TrainPlanVO[]> => {
  return request({
    url: '/edu/trainPlan/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全教育培训详细
 * @param id
 */
export const getTrainPlan = (id: string | number): AxiosPromise<TrainPlanVO> => {
  return request({
    url: '/edu/trainPlan/' + id,
    method: 'get'
  });
};

/**
 * 新增安全教育培训
 * @param data
 */
export const addTrainPlan = (data: TrainPlanForm) => {
  return request({
    url: '/edu/trainPlan',
    method: 'post',
    data: data
  });
};

/**
 * 修改安全教育培训
 * @param data
 */
export const updateTrainPlan = (data: TrainPlanForm) => {
  return request({
    url: '/edu/trainPlan',
    method: 'put',
    data: data
  });
};

/**
 * 删除安全教育培训
 * @param id
 */
export const delTrainPlan = (id: string | number | Array<string | number>) => {
  return request({
    url: '/edu/trainPlan/' + id,
    method: 'delete'
  });
};
