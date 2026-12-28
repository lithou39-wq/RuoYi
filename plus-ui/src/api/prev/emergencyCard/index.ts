import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmergencyCardVO, EmergencyCardForm, EmergencyCardQuery } from '@/api/prev/emergencyCard/types';

/**
 * 查询三卡信息-应急卡列表
 * @param query
 * @returns {*}
 */

export const listEmergencyCard = (query?: EmergencyCardQuery): AxiosPromise<EmergencyCardVO[]> => {
  return request({
    url: '/prev/emergencyCard/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询三卡信息-应急卡详细
 * @param id
 */
export const getEmergencyCard = (id: string | number): AxiosPromise<EmergencyCardVO> => {
  return request({
    url: '/prev/emergencyCard/' + id,
    method: 'get'
  });
};

/**
 * 新增三卡信息-应急卡
 * @param data
 */
export const addEmergencyCard = (data: EmergencyCardForm) => {
  return request({
    url: '/prev/emergencyCard',
    method: 'post',
    data: data
  });
};

/**
 * 修改三卡信息-应急卡
 * @param data
 */
export const updateEmergencyCard = (data: EmergencyCardForm) => {
  return request({
    url: '/prev/emergencyCard',
    method: 'put',
    data: data
  });
};

/**
 * 删除三卡信息-应急卡
 * @param id
 */
export const delEmergencyCard = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/emergencyCard/' + id,
    method: 'delete'
  });
};
