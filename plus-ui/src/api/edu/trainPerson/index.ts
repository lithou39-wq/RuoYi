import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TrainPersonVO, TrainPersonForm, TrainPersonQuery } from '@/api/edu/trainPerson/types';

/**
 * 查询安全培训人员考试记录列表
 * @param query
 * @returns {*}
 */

export const listTrainPerson = (query?: TrainPersonQuery): AxiosPromise<TrainPersonVO[]> => {
  return request({
    url: '/edu/trainPerson/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询安全培训人员考试记录详细
 * @param id
 */
export const getTrainPerson = (id: string | number): AxiosPromise<TrainPersonVO> => {
  return request({
    url: '/edu/trainPerson/' + id,
    method: 'get'
  });
};

/**
 * 新增安全培训人员考试记录
 * @param data
 */
export const addTrainPerson = (data: TrainPersonForm) => {
  return request({
    url: '/edu/trainPerson',
    method: 'post',
    data: data
  });
};

/**
 * 修改安全培训人员考试记录
 * @param data
 */
export const updateTrainPerson = (data: TrainPersonForm) => {
  return request({
    url: '/edu/trainPerson',
    method: 'put',
    data: data
  });
};

/**
 * 删除安全培训人员考试记录
 * @param id
 */
export const delTrainPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/edu/trainPerson/' + id,
    method: 'delete'
  });
};
