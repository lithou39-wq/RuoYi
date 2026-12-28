import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsSafetyTrainingVO, UnitsSafetyTrainingForm, UnitsSafetyTrainingQuery } from '@/api/third/unitsSafetyTraining/types';

/**
 * 查询第三方单位安全教育培训记录列表
 * @param query
 * @returns {*}
 */

export const listUnitsSafetyTraining = (query?: UnitsSafetyTrainingQuery): AxiosPromise<UnitsSafetyTrainingVO[]> => {
  return request({
    url: '/third/unitsSafetyTraining/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位安全教育培训记录列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsSafetyTraining = (query?: UnitsSafetyTrainingQuery): AxiosPromise<UnitsSafetyTrainingVO[]> => {
  return request({
    url: '/third/unitsSafetyTraining/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位安全教育培训记录详细
 * @param id
 */
export const getUnitsSafetyTraining = (id: string | number): AxiosPromise<UnitsSafetyTrainingVO> => {
  return request({
    url: '/third/unitsSafetyTraining/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位安全教育培训记录
 * @param data
 */
export const addUnitsSafetyTraining = (data: UnitsSafetyTrainingForm) => {
  return request({
    url: '/third/unitsSafetyTraining',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位安全教育培训记录
 * @param data
 */
export const updateUnitsSafetyTraining = (data: UnitsSafetyTrainingForm) => {
  return request({
    url: '/third/unitsSafetyTraining',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位安全教育培训记录
 * @param id
 */
export const delUnitsSafetyTraining = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsSafetyTraining/' + id,
    method: 'delete'
  });
};
