import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeDrillPlanVO, EmeDrillPlanForm, EmeDrillPlanQuery } from '@/api/eme/emeDrillPlan/types';

/**
 * 查询应急演练计划信息列表
 * @param query
 * @returns {*}
 */

export const listEmeDrillPlan = (query?: EmeDrillPlanQuery): AxiosPromise<EmeDrillPlanVO[]> => {
  return request({
    url: '/eme/emeDrillPlan/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急演练计划信息详细
 * @param id
 */
export const getEmeDrillPlan = (id: string | number): AxiosPromise<EmeDrillPlanVO> => {
  return request({
    url: '/eme/emeDrillPlan/' + id,
    method: 'get'
  });
};

/**
 * 新增应急演练计划信息
 * @param data
 */
export const addEmeDrillPlan = (data: EmeDrillPlanForm) => {
  return request({
    url: '/eme/emeDrillPlan',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急演练计划信息
 * @param data
 */
export const updateEmeDrillPlan = (data: EmeDrillPlanForm) => {
  return request({
    url: '/eme/emeDrillPlan',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急演练计划信息
 * @param id
 */
export const delEmeDrillPlan = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeDrillPlan/' + id,
    method: 'delete'
  });
};
/**
 * 查询所有应急演练计划列表
 */
export const listAllEmeDrillPlan = (): AxiosPromise<EmeDrillPlanVO[]> => {
  return request({
    url: '/eme/emeDrillPlan/listAll',
    method: 'get'
  });
};
